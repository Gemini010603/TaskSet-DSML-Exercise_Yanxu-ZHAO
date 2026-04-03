/**
 */
package fr.se301b.taskset.impl;

import fr.se301b.taskset.Connection;
import fr.se301b.taskset.Port;
import fr.se301b.taskset.TaskSet;
import fr.se301b.taskset.TasksetPackage;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Connection</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.se301b.taskset.impl.ConnectionImpl#getQueueSize <em>Queue Size</em>}</li>
 *   <li>{@link fr.se301b.taskset.impl.ConnectionImpl#getSourcePort <em>Source Port</em>}</li>
 *   <li>{@link fr.se301b.taskset.impl.ConnectionImpl#getDestPort <em>Dest Port</em>}</li>
 *   <li>{@link fr.se301b.taskset.impl.ConnectionImpl#getTaskSet <em>Task Set</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ConnectionImpl extends NamedElementImpl implements Connection {
	/**
	 * The default value of the '{@link #getQueueSize() <em>Queue Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getQueueSize()
	 * @generated
	 * @ordered
	 */
	protected static final int QUEUE_SIZE_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getQueueSize() <em>Queue Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getQueueSize()
	 * @generated
	 * @ordered
	 */
	protected int queueSize = QUEUE_SIZE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getSourcePort() <em>Source Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSourcePort()
	 * @generated
	 * @ordered
	 */
	protected Port sourcePort;

	/**
	 * The cached value of the '{@link #getDestPort() <em>Dest Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDestPort()
	 * @generated
	 * @ordered
	 */
	protected Port destPort;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ConnectionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TasksetPackage.Literals.CONNECTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getQueueSize() {
		return queueSize;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setQueueSize(int newQueueSize) {
		int oldQueueSize = queueSize;
		queueSize = newQueueSize;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TasksetPackage.CONNECTION__QUEUE_SIZE, oldQueueSize,
					queueSize));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Port getSourcePort() {
		if (sourcePort != null && sourcePort.eIsProxy()) {
			InternalEObject oldSourcePort = (InternalEObject) sourcePort;
			sourcePort = (Port) eResolveProxy(oldSourcePort);
			if (sourcePort != oldSourcePort) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, TasksetPackage.CONNECTION__SOURCE_PORT,
							oldSourcePort, sourcePort));
			}
		}
		return sourcePort;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port basicGetSourcePort() {
		return sourcePort;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetSourcePort(Port newSourcePort, NotificationChain msgs) {
		Port oldSourcePort = sourcePort;
		sourcePort = newSourcePort;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					TasksetPackage.CONNECTION__SOURCE_PORT, oldSourcePort, newSourcePort);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSourcePort(Port newSourcePort) {
		if (newSourcePort != sourcePort) {
			NotificationChain msgs = null;
			if (sourcePort != null)
				msgs = ((InternalEObject) sourcePort).eInverseRemove(this, TasksetPackage.PORT__OUTGOING_CONNECTIONS,
						Port.class, msgs);
			if (newSourcePort != null)
				msgs = ((InternalEObject) newSourcePort).eInverseAdd(this, TasksetPackage.PORT__OUTGOING_CONNECTIONS,
						Port.class, msgs);
			msgs = basicSetSourcePort(newSourcePort, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TasksetPackage.CONNECTION__SOURCE_PORT, newSourcePort,
					newSourcePort));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Port getDestPort() {
		if (destPort != null && destPort.eIsProxy()) {
			InternalEObject oldDestPort = (InternalEObject) destPort;
			destPort = (Port) eResolveProxy(oldDestPort);
			if (destPort != oldDestPort) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, TasksetPackage.CONNECTION__DEST_PORT,
							oldDestPort, destPort));
			}
		}
		return destPort;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port basicGetDestPort() {
		return destPort;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetDestPort(Port newDestPort, NotificationChain msgs) {
		Port oldDestPort = destPort;
		destPort = newDestPort;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					TasksetPackage.CONNECTION__DEST_PORT, oldDestPort, newDestPort);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDestPort(Port newDestPort) {
		if (newDestPort != destPort) {
			NotificationChain msgs = null;
			if (destPort != null)
				msgs = ((InternalEObject) destPort).eInverseRemove(this, TasksetPackage.PORT__INCOMING_CONNECTIONS,
						Port.class, msgs);
			if (newDestPort != null)
				msgs = ((InternalEObject) newDestPort).eInverseAdd(this, TasksetPackage.PORT__INCOMING_CONNECTIONS,
						Port.class, msgs);
			msgs = basicSetDestPort(newDestPort, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TasksetPackage.CONNECTION__DEST_PORT, newDestPort,
					newDestPort));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TaskSet getTaskSet() {
		if (eContainerFeatureID() != TasksetPackage.CONNECTION__TASK_SET)
			return null;
		return (TaskSet) eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTaskSet(TaskSet newTaskSet, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject) newTaskSet, TasksetPackage.CONNECTION__TASK_SET, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTaskSet(TaskSet newTaskSet) {
		if (newTaskSet != eInternalContainer()
				|| (eContainerFeatureID() != TasksetPackage.CONNECTION__TASK_SET && newTaskSet != null)) {
			if (EcoreUtil.isAncestor(this, newTaskSet))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newTaskSet != null)
				msgs = ((InternalEObject) newTaskSet).eInverseAdd(this, TasksetPackage.TASK_SET__OWNED_CONNECTIONS,
						TaskSet.class, msgs);
			msgs = basicSetTaskSet(newTaskSet, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TasksetPackage.CONNECTION__TASK_SET, newTaskSet,
					newTaskSet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case TasksetPackage.CONNECTION__SOURCE_PORT:
			if (sourcePort != null)
				msgs = ((InternalEObject) sourcePort).eInverseRemove(this, TasksetPackage.PORT__OUTGOING_CONNECTIONS,
						Port.class, msgs);
			return basicSetSourcePort((Port) otherEnd, msgs);
		case TasksetPackage.CONNECTION__DEST_PORT:
			if (destPort != null)
				msgs = ((InternalEObject) destPort).eInverseRemove(this, TasksetPackage.PORT__INCOMING_CONNECTIONS,
						Port.class, msgs);
			return basicSetDestPort((Port) otherEnd, msgs);
		case TasksetPackage.CONNECTION__TASK_SET:
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			return basicSetTaskSet((TaskSet) otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case TasksetPackage.CONNECTION__SOURCE_PORT:
			return basicSetSourcePort(null, msgs);
		case TasksetPackage.CONNECTION__DEST_PORT:
			return basicSetDestPort(null, msgs);
		case TasksetPackage.CONNECTION__TASK_SET:
			return basicSetTaskSet(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
		case TasksetPackage.CONNECTION__TASK_SET:
			return eInternalContainer().eInverseRemove(this, TasksetPackage.TASK_SET__OWNED_CONNECTIONS, TaskSet.class,
					msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case TasksetPackage.CONNECTION__QUEUE_SIZE:
			return getQueueSize();
		case TasksetPackage.CONNECTION__SOURCE_PORT:
			if (resolve)
				return getSourcePort();
			return basicGetSourcePort();
		case TasksetPackage.CONNECTION__DEST_PORT:
			if (resolve)
				return getDestPort();
			return basicGetDestPort();
		case TasksetPackage.CONNECTION__TASK_SET:
			return getTaskSet();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case TasksetPackage.CONNECTION__QUEUE_SIZE:
			setQueueSize((Integer) newValue);
			return;
		case TasksetPackage.CONNECTION__SOURCE_PORT:
			setSourcePort((Port) newValue);
			return;
		case TasksetPackage.CONNECTION__DEST_PORT:
			setDestPort((Port) newValue);
			return;
		case TasksetPackage.CONNECTION__TASK_SET:
			setTaskSet((TaskSet) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case TasksetPackage.CONNECTION__QUEUE_SIZE:
			setQueueSize(QUEUE_SIZE_EDEFAULT);
			return;
		case TasksetPackage.CONNECTION__SOURCE_PORT:
			setSourcePort((Port) null);
			return;
		case TasksetPackage.CONNECTION__DEST_PORT:
			setDestPort((Port) null);
			return;
		case TasksetPackage.CONNECTION__TASK_SET:
			setTaskSet((TaskSet) null);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case TasksetPackage.CONNECTION__QUEUE_SIZE:
			return queueSize != QUEUE_SIZE_EDEFAULT;
		case TasksetPackage.CONNECTION__SOURCE_PORT:
			return sourcePort != null;
		case TasksetPackage.CONNECTION__DEST_PORT:
			return destPort != null;
		case TasksetPackage.CONNECTION__TASK_SET:
			return getTaskSet() != null;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (queueSize: ");
		result.append(queueSize);
		result.append(')');
		return result.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public String getQualifiedName() {
		Port source = getSourcePort();
		Port dest = getDestPort();
		if (getName() != null && source != null && dest != null) {
			return getName() + ":" + source.getQualifiedName() + "->" + dest.getQualifiedName();
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public boolean isSetQualifiedName() {
		return false;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	@Override
	public void unsetQualifiedName() {
		// Do nothing
	}
} //ConnectionImpl
